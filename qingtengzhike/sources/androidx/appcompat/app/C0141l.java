package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.view.C0150d;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.C0300j2;
import androidx.core.view.C0664b1;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p014c.C1367j;
import p071k.C2613g;

/* renamed from: androidx.appcompat.app.l */
/* loaded from: classes.dex */
public class C0141l {

    /* renamed from: b */
    private static final Class<?>[] f473b = {Context.class, AttributeSet.class};

    /* renamed from: c */
    private static final int[] f474c = {R.attr.onClick};

    /* renamed from: d */
    private static final int[] f475d = {R.attr.accessibilityHeading};

    /* renamed from: e */
    private static final int[] f476e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f */
    private static final int[] f477f = {R.attr.screenReaderFocusable};

    /* renamed from: g */
    private static final String[] f478g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h */
    private static final C2613g<String, Constructor<? extends View>> f479h = new C2613g<>();

    /* renamed from: a */
    private final Object[] f480a = new Object[2];

    /* renamed from: androidx.appcompat.app.l$a */
    private static class a implements View.OnClickListener {

        /* renamed from: c */
        private final View f481c;

        /* renamed from: f */
        private final String f482f;

        /* renamed from: g */
        private Method f483g;

        /* renamed from: h */
        private Context f484h;

        public a(View view, String str) {
            this.f481c = view;
            this.f482f = str;
        }

        /* renamed from: a */
        private void m501a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f482f, View.class)) != null) {
                        this.f483g = method;
                        this.f484h = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id = this.f481c.getId();
            if (id == -1) {
                str = "";
            } else {
                str = " with id '" + this.f481c.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f482f + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f481c.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f483g == null) {
                m501a(this.f481c.getContext());
            }
            try {
                this.f483g.invoke(this.f484h, view);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException("Could not execute method for android:onClick", e7);
            }
        }
    }

    /* renamed from: a */
    private void m479a(Context context, View view, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f475d);
        if (obtainStyledAttributes.hasValue(0)) {
            C0664b1.m3640v0(view, obtainStyledAttributes.getBoolean(0, false));
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f476e);
        if (obtainStyledAttributes2.hasValue(0)) {
            C0664b1.m3644x0(view, obtainStyledAttributes2.getString(0));
        }
        obtainStyledAttributes2.recycle();
        TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f477f);
        if (obtainStyledAttributes3.hasValue(0)) {
            C0664b1.m3574M0(view, obtainStyledAttributes3.getBoolean(0, false));
        }
        obtainStyledAttributes3.recycle();
    }

    /* renamed from: b */
    private void m480b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && C0664b1.m3587T(view)) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f474c);
            String string = obtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: s */
    private View m481s(Context context, String str, String str2) {
        String str3;
        C2613g<String, Constructor<? extends View>> c2613g = f479h;
        Constructor<? extends View> constructor = c2613g.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f473b);
            c2613g.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f480a);
    }

    /* renamed from: t */
    private View m482t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f480a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m481s(context, str, null);
            }
            int i6 = 0;
            while (true) {
                String[] strArr = f478g;
                if (i6 >= strArr.length) {
                    return null;
                }
                View m481s = m481s(context, str, strArr[i6]);
                if (m481s != null) {
                    return m481s;
                }
                i6++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f480a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    /* renamed from: u */
    private static Context m483u(Context context, AttributeSet attributeSet, boolean z5, boolean z6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1367j.View, 0, 0);
        int resourceId = z5 ? obtainStyledAttributes.getResourceId(C1367j.View_android_theme, 0) : 0;
        if (z6 && resourceId == 0 && (resourceId = obtainStyledAttributes.getResourceId(C1367j.View_theme, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? ((context instanceof C0150d) && ((C0150d) context).m574c() == resourceId) ? context : new C0150d(context, resourceId) : context;
    }

    /* renamed from: v */
    private void m484v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    /* renamed from: c */
    protected AppCompatAutoCompleteTextView mo485c(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    /* renamed from: d */
    protected AppCompatButton mo486d(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    /* renamed from: e */
    protected AppCompatCheckBox mo487e(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    /* renamed from: f */
    protected AppCompatCheckedTextView m488f(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    /* renamed from: g */
    protected AppCompatEditText m489g(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    /* renamed from: h */
    protected AppCompatImageButton m490h(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    /* renamed from: i */
    protected AppCompatImageView m491i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    /* renamed from: j */
    protected AppCompatMultiAutoCompleteTextView m492j(Context context, AttributeSet attributeSet) {
        return new AppCompatMultiAutoCompleteTextView(context, attributeSet);
    }

    /* renamed from: k */
    protected AppCompatRadioButton mo493k(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    /* renamed from: l */
    protected AppCompatRatingBar m494l(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    /* renamed from: m */
    protected AppCompatSeekBar m495m(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    /* renamed from: n */
    protected AppCompatSpinner m496n(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    /* renamed from: o */
    protected AppCompatTextView mo497o(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    /* renamed from: p */
    protected AppCompatToggleButton m498p(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    /* renamed from: q */
    protected View m499q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* renamed from: r */
    final View m500r(View view, String str, Context context, AttributeSet attributeSet, boolean z5, boolean z6, boolean z7, boolean z8) {
        Context context2;
        View m494l;
        context2 = (!z5 || view == null) ? context : view.getContext();
        if (z6 || z7) {
            context2 = m483u(context2, attributeSet, z6, z7);
        }
        if (z8) {
            context2 = C0300j2.m1290b(context2);
        }
        str.hashCode();
        switch (str) {
            case "RatingBar":
                m494l = m494l(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "CheckedTextView":
                m494l = m488f(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "MultiAutoCompleteTextView":
                m494l = m492j(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "TextView":
                m494l = mo497o(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "ImageButton":
                m494l = m490h(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "SeekBar":
                m494l = m495m(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "Spinner":
                m494l = m496n(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "RadioButton":
                m494l = mo493k(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "ToggleButton":
                m494l = m498p(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "ImageView":
                m494l = m491i(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "AutoCompleteTextView":
                m494l = mo485c(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "CheckBox":
                m494l = mo487e(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "EditText":
                m494l = m489g(context2, attributeSet);
                m484v(m494l, str);
                break;
            case "Button":
                m494l = mo486d(context2, attributeSet);
                m484v(m494l, str);
                break;
            default:
                m494l = m499q(context2, str, attributeSet);
                break;
        }
        if (m494l == null && context != context2) {
            m494l = m482t(context2, str, attributeSet);
        }
        if (m494l != null) {
            m480b(m494l, attributeSet);
            m479a(context2, m494l, attributeSet);
        }
        return m494l;
    }
}
